package ensa.ma.sensors.ui.sensors;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import ensa.ma.sensors.R;
import ensa.ma.sensors.beans.SensorItem;
import ensa.ma.sensors.ui.sensors.ListSonsorsFragment.OnListFragmentInteractionListener;

public class ListSonsorsFragmentRecyclerViewAdapter extends RecyclerView.Adapter<ListSonsorsFragmentRecyclerViewAdapter.ViewHolder> {

    private final List<SensorItem> mValues;
    private final OnListFragmentInteractionListener mListener;

    public ListSonsorsFragmentRecyclerViewAdapter(List<SensorItem> items, OnListFragmentInteractionListener listener) {
        mValues = items;
        mListener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.fragment_listsonsors, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(final ViewHolder holder, int position) {
        holder.mItem = mValues.get(position);
        holder.mIdView.setText(holder.mItem.id);
        holder.mNameView.setText(holder.mItem.name);
        holder.mVersionView.setText(holder.mItem.version);
        holder.mVendorView.setText(holder.mItem.vendor);
        holder.mTypeView.setText(holder.mItem.type);

        holder.mResolutionView.setText(holder.mItem.resolution);
        holder.mPowerView.setText(holder.mItem.power);
        holder.mMaximumRangeView.setText(holder.mItem.range);
        holder.mMaximumSpeedView.setText(holder.mItem.max_speed);

        holder.mView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (null != mListener) {
                    mListener.onListFragmentInteraction(holder.mItem);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return mValues.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public final View mView;
        public final TextView mIdView;
        public final TextView mNameView;
        public final TextView mTypeView;
        public final TextView mVendorView;
        public final TextView mVersionView;
        public final TextView mResolutionView;
        public final TextView mMaximumRangeView;
        public final TextView mPowerView;
        public final TextView mMaximumSpeedView;
        public SensorItem mItem;

        public ViewHolder(View view) {
            super(view);
            mView = view;
            mIdView = view.findViewById(R.id.item_number);
            mNameView = view.findViewById(R.id.name);
            mTypeView = view.findViewById(R.id.type);
            mVendorView = view.findViewById(R.id.vendor);
            mVersionView = view.findViewById(R.id.version);
            mResolutionView = view.findViewById(R.id.resolution);
            mMaximumRangeView = view.findViewById(R.id.maximum_range);
            mPowerView = view.findViewById(R.id.power);
            mMaximumSpeedView = view.findViewById(R.id.maximum_speed);
        }

        @NonNull
        @Override
        public String toString() {
            return super.toString() + " '" + mNameView.getText() + "'";
        }
    }
}
