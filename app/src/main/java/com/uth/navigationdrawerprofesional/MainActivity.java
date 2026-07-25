package com.uth.navigationdrawerprofesional;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

import com.google.android.material.navigation.NavigationView;
import com.uth.navigationdrawerprofesional.fragments.ClientesFragment;
import com.uth.navigationdrawerprofesional.fragments.ConfiguracionFragment;
import com.uth.navigationdrawerprofesional.fragments.DashboardFragment;
import com.uth.navigationdrawerprofesional.fragments.ProductosFragment;
import com.uth.navigationdrawerprofesional.fragments.VentasFragment;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private DrawerLayout drawerLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawer_layout);
        NavigationView navigationView = findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);


        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();


        ViewCompat.setOnApplyWindowInsetsListener(drawerLayout, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new DashboardFragment())
                    .commit();
            navigationView.setCheckedItem(R.id.nav_dashboard);
            setTitle("Dashboard");
        }
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        Fragment selectedFragment = null;
        int id = item.getItemId();


        if (id == R.id.nav_dashboard) {
            selectedFragment = new DashboardFragment();
            setTitle("Dashboard");
        } else if (id == R.id.nav_clientes) {
            selectedFragment = new ClientesFragment();
            setTitle("Clientes");
        } else if (id == R.id.nav_productos) {
            selectedFragment = new ProductosFragment();
            setTitle("Productos");
        } else if (id == R.id.nav_ventas) {
            selectedFragment = new VentasFragment();
            setTitle("Ventas");
        } else if (id == R.id.nav_configuracion) {
            selectedFragment = new ConfiguracionFragment();
            setTitle("Configuración");
        } else if (id == R.id.nav_cerrar_sesion) {

            drawerLayout.closeDrawer(GravityCompat.START);


            new androidx.appcompat.app.AlertDialog.Builder(this)
                    .setTitle("Cerrar Sesión")
                    .setMessage("¿Está seguro de que desea cerrar sesión?")
                    .setPositiveButton("Sí", (dialog, which) -> {

                        finishAffinity();
                    })
                    .setNegativeButton("Cancelar", (dialog, which) -> {
                        dialog.dismiss();
                    })
                    .show();

            return true;
        }


        if (selectedFragment != null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, selectedFragment)
                    .commit();
        }


        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

}