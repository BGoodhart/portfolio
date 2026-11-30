# Skeeball Arcade Machine

A workshop build that combines a wooden skeeball cabinet, a curved launch ramp, and an electronic scoreboard.

I created the CAD design and built the entire wooden structure, including the cabinet, lane, and ramp. I also contributed some wiring and scoring code.

![Assembled skeeball machine showing the lane, scoring rings, and scoreboard](photos/assembled-machine.jpg)

## Cabinet and ramp

The photos show the lane from its wooden frame to the assembled cabinet. The crossmembers support the play surface, and the curved end of the lane directs the ball up toward the scoring rings.

![Lane framing with wooden crossmembers before the playing surface was installed](photos/lane-frame.jpg)

![Side profile of the curved ramp held in place with clamps](photos/ramp-profile.jpg)

## Ball detection and scoring

We mounted infrared (IR) sensors beneath the scoring holes to detect balls as they passed through. One issue was that a sensor could register the same ball twice, awarding points twice for one shot.

I proposed a one-second cooldown for each sensor after a valid detection. During that second, the scoring code would ignore repeat triggers from that sensor while the other holes could still register a score.

![Close-up of an infrared sensor mounted beside a scoring hole](photos/ir-sensor-closeup.jpg)

![Underside of the scoring board showing the sensors and wiring across multiple holes](photos/ir-sensor-wiring.jpg)

## Scoreboard prototype

The bench prototype shows one illuminated seven-segment LED digit. The assembled cabinet has a four-digit scoreboard above the targets.

![Lit single-digit LED prototype with its wiring visible](photos/led-prototype.jpg)

## Side view

![Side view of the assembled wooden cabinet and full-length lane](photos/side-view.jpg)
