package com.krishisahay.thread;

import com.krishisahay.model.FarmerRequest;
import com.krishisahay.model.YieldLevel;

public class FarmerRequestThread extends Thread {
    private final FarmerRequest request;
    private final String recommendedCrop;
    private final YieldLevel yieldLevel;

    public FarmerRequestThread(FarmerRequest request, String recommendedCrop, YieldLevel yieldLevel) {
        this.request = request;
        this.recommendedCrop = recommendedCrop;
        this.yieldLevel = yieldLevel;
    }

    @Override
    public void run() {
        // Simulate processing additional farmer analytics asynchronously
        try {
            Thread.sleep(300);
            System.out.println("Processing farmer request in thread: " + request.getFarmerName());
            System.out.println("Recommended crop: " + recommendedCrop + ", Yield: " + yieldLevel);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
