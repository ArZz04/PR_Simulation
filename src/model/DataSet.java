package model;

import java.util.ArrayList;
import java.util.List;

public class DataSet {
    private List<DataPoint> data;

    public DataSet() {
        data = new ArrayList<>();

        data.add(new DataPoint(41.9, 29.1, 251.3));
        data.add(new DataPoint(43.4, 29.3, 251.3));
        data.add(new DataPoint(43.9, 29.5, 248.3));
        data.add(new DataPoint(44.5, 29.7, 267.5));
        data.add(new DataPoint(47.3, 29.9, 273.0));
        data.add(new DataPoint(47.5, 30.3, 276.5));
        data.add(new DataPoint(47.9, 30.5, 270.3));
        data.add(new DataPoint(50.2, 30.7, 274.9));
        data.add(new DataPoint(52.8, 30.8, 285.0));
        data.add(new DataPoint(53.2, 30.9, 290.0));
        data.add(new DataPoint(56.7, 31.5, 297.0));
        data.add(new DataPoint(57.0, 31.7, 302.5));
        data.add(new DataPoint(63.5, 31.9, 304.5));
        data.add(new DataPoint(65.3, 32.0, 309.3));
        data.add(new DataPoint(71.1, 32.1, 321.7));
        data.add(new DataPoint(77.0, 32.5, 330.7));
        data.add(new DataPoint(77.8, 32.9, 349.0));
    }

    public DataPoint[] getData() {
        return data.toArray(new DataPoint[0]);
    }
}
