package com.svalero.todolist.activity;

import android.graphics.BitmapFactory;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.mapbox.geojson.Point;
import com.mapbox.maps.MapView;
import com.mapbox.maps.Style;
import com.mapbox.maps.plugin.annotation.generated.PointAnnotationManager;
import com.mapbox.maps.plugin.annotation.generated.PointAnnotationOptions;
import com.svalero.todolist.R;
import com.svalero.todolist.db.AppDatabase;
import com.svalero.todolist.db.DatabaseUtil;
import com.svalero.todolist.domain.Task;
import com.svalero.todolist.util.MapUtils;

import java.util.List;

public class MapActivity extends AppCompatActivity implements Style.OnStyleLoaded {

    private MapView mapView;
    private PointAnnotationManager pointAnnotationManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map);

        mapView = findViewById(R.id.mainMap);
        mapView.getMapboxMap().loadStyleUri(Style.MAPBOX_STREETS, this);

        pointAnnotationManager = MapUtils.buildAnnotationManager(mapView);
    }

    @Override
    public void onStyleLoaded(@NonNull Style style) {
        final AppDatabase db = DatabaseUtil.getDb(this);
        List<Task> allTasks = db.taskDao().findAll();
        showTasksAsMarkers(allTasks);
    }

    private void showTasksAsMarkers(List<Task> tasks) {
        tasks.forEach(task -> {
            Point point = Point.fromLngLat(task.getLongitude(), task.getLatitude());
            MapUtils.addMarker(this, pointAnnotationManager, point, task.getName());
        });
    }
}