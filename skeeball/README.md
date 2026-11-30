# Skeeball Arcade Machine

Roll a ball down the lane and the curved ramp sends it up toward a bank of numbered targets. When the ball drops through a hole, an infrared sensor beneath the playfield registers the shot and the four-digit scoreboard updates. The ball returns to the front for the next roll.

I designed the machine in CAD and built the entire wooden structure, from the frame under the lane to the cabinet that holds the targets and scoreboard. I also helped wire the sensors and contributed to the scoring code.

![Assembled skeeball machine showing the lane, scoring rings, and scoreboard](photos/assembled-machine.jpg)

## Turning the CAD model into a playable lane

I built the lane frame with crossmembers that support the playing surface, then clamped the curved ramp in place at the end of the lane. That curve is what launches the ball toward the targets when it reaches the end of the rolling surface.

![Lane framing with wooden crossmembers before the playing surface was installed](photos/lane-frame.jpg)

![Side profile of the curved ramp held in place with clamps](photos/ramp-profile.jpg)

## When one shot scored twice

We mounted infrared sensors underneath the scoring holes, where they could detect a ball as it dropped through. During testing, we found that a single ball could trigger the same sensor twice and earn points twice on one shot.

I proposed giving each sensor its own one-second cooldown. The first trigger would count immediately. For the next second, the scoring code would ignore repeat triggers from that hole while the other holes could still score.

![Close-up of an infrared sensor mounted beside a scoring hole](photos/ir-sensor-closeup.jpg)

![Underside of the scoring board showing the sensors and wiring across multiple holes](photos/ir-sensor-wiring.jpg)

## From one LED digit to a scoreboard

We tried out the display on the bench with a single seven-segment LED digit. On the assembled machine, four digits sit above the targets so players can see their score from the front of the lane.

![Lit single-digit LED prototype with its wiring visible](photos/led-prototype.jpg)

## Side view

![Side view of the assembled wooden cabinet and full-length lane](photos/side-view.jpg)
