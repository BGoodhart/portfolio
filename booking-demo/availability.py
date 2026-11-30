"""Find appointment slots in a synthetic workday."""
import argparse


def available_starts(
    day_start: int, day_end: int, bookings: list[tuple[int, int]], duration: int
) -> list[int]:
    """Return start times in minutes since midnight on a 15-minute grid."""
    if duration <= 0:
        raise ValueError("Duration must be positive.")
    return [
        start
        for start in range(day_start, day_end - duration + 1, 15)
        if all(
            start + duration <= booked_start or start >= booked_end
            for booked_start, booked_end in bookings
        )
    ]


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--duration", type=int, default=30, help="Appointment length in minutes")
    args = parser.parse_args()
    if args.duration <= 0:
        parser.error("--duration must be positive")
    starts = available_starts(9 * 60, 12 * 60, [(570, 615)], args.duration)
    for start in starts:
        print(f"{start // 60:02d}:{start % 60:02d}")
    if not starts:
        print("No available slots")


if __name__ == "__main__":
    main()
