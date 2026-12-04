1. What changed from the spec, and why?
   From the spec, we had already completed the MVP, allowing players to serve customers in a single lane and progress through a seven-day cycle. In later updates, we updated the countdown timer and scoring system
   based on the time spent by the player while completing the calculator and scanning system. We also added new features such as checkout accuracy and the Express Lane that gives players another choice and making
   the gameplay more engaging.
2. What does “separation of concerns” mean to you after this project?
   After our project, I believe separation of concerns means that each class in MVC structure has their own duty, which is an important mindset we should have in future development. Diving upworks into different
   classes improves the efficiency and accuracy in reviewing, future updating and debugging.
3. Where did keeping the model and view apart pay off?
   Keeping the model and view apart makes testing, updating and debugging easier to be in independent classes. For example, we could change the countdown system and customer information were displayed without
   influencing game rules or creating bugs or conflicts with gamecontroller. It's also more efficient for us to look for the place we need to change when we want to update or locate problems in the display or
   gameplay individually.
4. What did adding your D4 feature reveal about your design — and what would you draw differently if you started over?
   D4 updates the gaming expereince. Specifically, we added a new express lane as option, better experience with the timer and calculator, and better calcution of scoring in the game. In conclusion, D4 reveals our
   concern in gaming experience and balancing. If we start over, we will know exactly what number do we need to make our game to be the most fun, balanced, and enjoyable.
5. Where did MVC feel like overhead, and how did you handle it?
   As a console game, we used text to present the game without any graphics. So in order to implement a real-time countdown, we needed the timer to keep updating and detect whether the time ran out while waiting for
   player's input. We kept the game rules in the model and let the controller take input and update display, and had the view read the current state. Specifically for the timer, we used input reading with a timeout
   to update the timer once per second while waiting for input. This allowed the game to detect when time ran out without pressing Enter. However, we still let GameController handles too many duties, so there is room
   for future simplification.
6. How did your approach to using GenAI shift across all three projects? (Draw on your GenAI notes from each deliverable.)
   My part in completing our game doesn't require massive assistance from GenAI. Currently the main usage is to search for real prices and names of groceries from walmart and I added them into the GroceryLib. For
   anything else, I simply used the code I've written before since my last project is also a similar shopkeeper simulation game.
