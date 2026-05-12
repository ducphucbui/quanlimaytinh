/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 * Simple Exponential Smoothing implementation
 */
public class ExponentialSmoothing {
    private double alpha;
    private double[] smoothed;

    public ExponentialSmoothing(double[] data, double alpha) {
        this.alpha = alpha;
        smoothed = new double[data.length];
        smoothed[0] = data[0]; // initial value
        for (int i = 1; i < data.length; i++) {
            smoothed[i] = alpha * data[i] + (1 - alpha) * smoothed[i - 1];
        }
    }

    public double forecast(int steps) {
        // Forecast next steps using the last smoothed value
        return smoothed[smoothed.length - 1];
    }

    public double[] getSmoothed() {
        return smoothed;
    }
}