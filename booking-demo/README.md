# Booking availability demo

This standalone Python demo finds open 30-minute appointments in a workday using synthetic bookings. It illustrates the scheduling problem behind the TNaxis booking flow with a small, runnable example.

Run with Python 3:

```sh
python availability.py
python availability.py --duration 45
```

The example workday runs from 09:00 to 12:00, with an existing booking from 09:30 to 10:15. Candidate starts are spaced 15 minutes apart. A candidate may touch a booking boundary. The demo uses local clock times and a fixed workday, so it has no accounts, credentials, network calls, or real customer data.
