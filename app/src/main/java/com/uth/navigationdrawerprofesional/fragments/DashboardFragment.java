package com.uth.navigationdrawerprofesional.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.uth.navigationdrawerprofesional.R;

import android.widget.TextView;
import com.uth.navigationdrawerprofesional.utils.DateUtils;

public class DashboardFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dashboard, container, false);

        TextView tvDate = view.findViewById(R.id.tvDate);
        tvDate.setText(DateUtils.getCurrentDate());

        return view;
    }
}
