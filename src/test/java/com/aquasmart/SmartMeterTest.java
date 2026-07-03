package com.aquasmart;

import com.aquasmart.SmartMeter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SmartMeterTest {

    @Test
    public void testLoadTokenReopensClosedValve() {
        SmartMeter meter = new SmartMeter("METER-001", 50.0);
        meter.recordConsumption(1.0);

        assertFalse(meter.isValveOpen());

        meter.loadToken(100.0);

        assertTrue(meter.isValveOpen());
    }

    @Test
    public void testConsumptionBeyondAvailableCreditClosesValve() {
        SmartMeter meter = new SmartMeter("My-MEter", 100.0);

        meter.recordConsumption(3.0);

        assertFalse(meter.isValveOpen());
        assertEquals(0.0, meter.getCreditBalance());
    }
}