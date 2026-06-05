package com.example.eventmanagement;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
/*
public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.BookingViewHolder> {

    private final List<BookingData> bookingList;  // Data source for the adapter

    public BookingAdapter(List<BookingData> bookingList) {
        this.bookingList = bookingList;  // Assign the data source
    }

    @NonNull
    @Override
    public BookingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.booking_list_item, parent, false);  // Inflate the layout for each item
        return new BookingViewHolder(itemView);  // Return the view holder
    }

    @Override
    public void onBindViewHolder(@NonNull BookingViewHolder holder, int position) {
        BookingData booking = bookingList.get(position);  // Get the booking at the specified position
        holder.customerName.setText("Customer: " + booking.getCustomerName());  // Set customer name
        holder.eventType.setText("Event: " + booking.getEventType());  // Set event type
        holder.eventDate.setText("Date: " + booking.getEventDate());  // Set event date
    }

    @Override
    public int getItemCount() {
        return bookingList.size();  // Return the total number of items
    }

    // Define the ViewHolder class for the adapter
    public static class BookingViewHolder extends RecyclerView.ViewHolder {
        TextView customerName;
        TextView eventType;
        TextView eventDate;

        public BookingViewHolder(@NonNull View itemView) {
            super(itemView);
            customerName = itemView.findViewById(R.id.customerName);
            eventType = itemView.findViewById(R.id.eventType);
            eventDate = itemView.findViewById(R.id.eventDate);
        }
    }
}

// BookingAdapter.java
public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.BookingViewHolder> {
    private final List<BookingData> bookingList;

    public BookingAdapter(List<BookingData> bookingList) {
        this.bookingList = bookingList;
    }

    @NonNull
    @Override
    public BookingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.booking_list_item, parent, false);
        return new BookingViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull BookingViewHolder holder, int position) {
        BookingData booking = bookingList.get(position);
        holder.customerName.setText("Customer: " + booking.getCustomerName());
        holder.eventType.setText("Event: " + booking.getEventType());
        holder.eventDate.setText("Date: " + booking.getEventDate());
    }

    @Override
    public int getItemCount() {
        return bookingList.size();
    }

    public static class BookingViewHolder extends RecyclerView.ViewHolder {
        TextView customerName;
        TextView eventType;
        TextView eventDate;

        public BookingViewHolder(@NonNull View itemView) {
            super(itemView);
            customerName = itemView.findViewById(R.id.customerName);
            eventType = itemView.findViewById(R.id.eventType);
            eventDate = itemView.findViewById(R.id.eventDate);
        }
    }
}
*/
public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.BookingViewHolder> {

    private final List<BookingData> bookingList;  // Data source for the adapter

    public BookingAdapter(List<BookingData> bookingList) {
        this.bookingList = bookingList;  // Initialize with list of bookings
    }

    @NonNull
    @Override
    public BookingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.booking_list_item, parent, false);  // Inflate layout for each item
        return new BookingViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull BookingViewHolder holder, int position) {
        BookingData booking = bookingList.get(position);  // Get the booking at the specified position

        // Set the text views
        holder.customerName.setText("Customer: " + booking.getCustomerName());
        holder.eventType.setText("Event: " + booking.getEventType());
        holder.eventDate.setText("Date: " + booking.getEventDate());

        // Set the event image
        holder.eventImage.setImageResource(booking.getEventImageRes());  // Set the correct image
    }

    @Override
    public int getItemCount() {
        return bookingList.size();  // Return total number of bookings
    }

    public static class BookingViewHolder extends RecyclerView.ViewHolder {
        TextView customerName;
        TextView eventType;
        TextView eventDate;
        ImageView eventImage;

        public BookingViewHolder(@NonNull View itemView) {
            super(itemView);
            customerName = itemView.findViewById(R.id.customerName);
            eventType = itemView.findViewById(R.id.eventType);
            eventDate = itemView.findViewById(R.id.eventDate);
            eventImage = itemView.findViewById(R.id.eventImage);  // Find the ImageView
        }
    }
}
