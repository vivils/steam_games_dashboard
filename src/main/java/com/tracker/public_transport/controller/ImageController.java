package com.tracker.public_transport.controller;

import com.tracker.public_transport.model.*;
import com.tracker.public_transport.service.JsonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.List;

@Controller
public class ImageController {
    private static List<Point> points = new ArrayList<>();

    private final JsonService jsonService;

    @Autowired
    public ImageController(JsonService jsonService) {
        this.jsonService = jsonService;
    }

    @GetMapping("/")
    public String showImage(Model model) {
        model.addAttribute("points", points);
        return "index";
    }

    @PostMapping("/add-point")
    @ResponseBody
    public Point addPoint(@RequestBody Point point) {
        points.add(point);
        return point;
    }

    @GetMapping("/get-points")
    @ResponseBody
    public List<Point> getPoints() {
        List<Point> freshPoints = new ArrayList<>(); // ← local list
        try {
            SiriWrapper wrapper = jsonService.parseJsonFile();
            List<VehicleActivity> activities = wrapper.getSiriResponse()
                    .getServiceDelivery()
                    .getVehicleMonitoringDelivery().getFirst()
                    .getVehicleActivity();

            for (VehicleActivity activity : activities) {
                VehicleLocation location = activity.getMonitoredVehicleJourney().getVehicleLocation();
                String reference = activity.getMonitoredVehicleJourney().getVehicleRef().getValue();
                double LON_MIN = 23.535168611;
                double LAT_MIN = 61.54441667;
                double LON_MAX = 24.048853611;
                double LAT_MAX = 61.420085278;
                double IMAGE_WIDTH = 989.0;
                double IMAGE_HEIGHT = 643.0;
                double lon = location.getLongitude();
                double lat = location.getLatitude();


                double normX = (lon - LON_MIN) / (LON_MAX - LON_MIN);
                double normY = (lat - LAT_MIN) / (LAT_MAX - LAT_MIN);
                double xPx = normX * IMAGE_WIDTH;
                double yPx = normY * IMAGE_HEIGHT;// - (normY * IMAGE_HEIGHT); // flip Y!

                if (lon > LON_MIN && lon < LON_MAX && lat > LAT_MAX && lat < LAT_MIN) {
                    freshPoints.add(new Point(xPx, yPx, reference));
                    System.out.println("Original values: " + lon + ", " + lat + "\n");
                    System.out.println("Normed values: " + normX + ", " + normY + "\n");
                    System.out.println(xPx + "" + yPx + "\n");
                }

                freshPoints.add(new Point(0,0,"NW"));
                freshPoints.add(new Point(IMAGE_WIDTH,0,"NE"));
                freshPoints.add(new Point(0,IMAGE_HEIGHT,"SW"));
                freshPoints.add(new Point(IMAGE_WIDTH,IMAGE_HEIGHT,"SE"));

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return freshPoints; // ← return fresh list, don't store
    }

    // Simple Point class
    public static class Point {
        private double x;
        private double y;
        private String label;

        // Constructors
        public Point() {}

        public Point(double x, double y, String label) {
            this.x = x;
            this.y = y;
            this.label = label;
        }

        // Getters and setters
        public double getX() { return x; }
        public void setX(double x) { this.x = x; }

        public double getY() { return y; }
        public void setY(double y) { this.y = y; }

        public String getLabel() { return label; }
        public void setLabel(String label) { this.label = label; }
    }
}