# Checkout Rush — Deliverable 5: Final Build

## How to Run the Project

Open `CS2114-Project-3` in Eclipse with `CS2-Support`, `CS2GraphWindowLib`, and `CS2DataStructuresLib` in the same workspace. The code and tests are in `src/CheckOutRushGame/`. Enable **Project > Build Automatically** to compile them.
- **Prior to Play:** Go to preferences or settings in Eclipse. Then type in the search bar: console. At the bottom of the settings in console, there will be a toggle-able setting called interpret ASCII control characters. Set that to on and also set on interpret carriage return (\r) as control character.
- **Game:** Right-click `Main.java` and select **Run As > Java Application**. In the console, choose **1** to serve the next customer or **2** to switch lanes. Type `scan` once per item, then enter the total and the change if prompted. During checkout, use `cart` to review scanned prices or enter `calc 2.50 + 3.25` to use the calculator.
- **Tests:** Right-click the package and select **Run As > JUnit Test**. In the JUnit run configuration, select **Java 17 or 21** under **JRE** and enter `-Djava.security.manager=allow` under **Arguments > VM arguments** for `student.TestCase`. The final suite passed all 60 tests with Java 17. The 58 model tests run independently of the view. The two `CheckoutConsoleTest` methods exercise input recovery, sale display, and the calculator through the game.

## Deliverable 4 Reflection

Deliverable 3 predicted changes to four classes. The Express Lane touched those four:

- `CheckoutSession` owns both FIFO queues, routes carts with three or fewer items to Express, and ends a successful shift after both queues are clear.
- `Customer.getItemCount()` lets the session route carts without removing items.
- `GameController.handleSwitchLane()` forwards the switch request and reports a rejection during checkout.
- `CheckoutView` reads the active lane and both waiting counts from the model on each refresh. It keeps no copy of model state.

`Queue`, `EmptyQueueException`, `GroceryLib`, `GroceryItem`, and `CalculatorView` stayed unchanged. For the Express Lane, the view reads the active-lane flag and waiting counts. Routing and switch validation stay in the model. We guaranteed one cart in each lane per shift because later days can otherwise generate only regular carts.

Compared with the D3 plan, we added manual scanning to exercise the early-payment guard and a shift recap before advancing. Timeout records a zero rating and ends the career, which required a change to `CheckoutGame`. The tests cover interleaved FIFO, lane boundaries, early or repeated payment, invalid amounts and expressions, and timeout.

The console displays the remaining checkout time about once a second while waiting for input and reports expiration without waiting for Enter. A read-only checkout status object would make the next display cheaper to add by providing the lane counts, timer, and payment phase in one call.

## Final Build

The final build keeps the Express Lane and seven-day career. It adds daily price inflation, sale prices, a scanned-cart review, and checkout accuracy as a separate measure from reputation. Wrong amounts cost five seconds, giving the player time to correct an error before the checkout timer expires.

### Three-Minute Demo

| Time | What to show |
| --- | --- |
| 0:00–0:35 | Launch Day 1, show both waiting counts, and explain the three-item Express limit. |
| 0:35–1:10 | Start the Regular checkout, try paying early, scan the four items, and complete payment. |
| 1:10–1:25 | Switch to Express and show the active lane. |
| 1:25–1:50 | Start the Express checkout, try switching mid-checkout, then finish the three-item sale. |
| 1:50–2:45 | Show the updated waiting counts and the passing tests for routing, interleaved FIFO, and shift completion. |
| 2:45–3:00 | Allow time for transitions and closing. |

## Final Attribution

| Class or test file | Team contribution |
| --- | --- |
| `Calculator.java` | Sudeep Rawal added and revised the calculator. Revised expression parsing, error handling, and numeric limits. |
| `CalculatorView.java` | Sudeep Rawal and Nimai Garg wrote, revised, and tested the calculator display. |
| `CheckoutConsoleTest.java` | Nimai Garg and Sudeep Rawal wrote and revised the console tests. Added coverage for sale prices, cart review, and calculator input. |
| `CheckoutGame.java` | Siqi Chen, Sudeep Rawal, and Nimai Garg wrote, revised, and tested the career model. Exposed the final win outcome to the view. |
| `CheckoutGameTest.java` | Siqi Chen, Sudeep Rawal, and Nimai Garg wrote, revised, and tested the career cases. Verified win and loss outcomes and updated the full-career test to handle cents exactly. |
| `CheckoutSession.java` | Nimai Garg, Siqi Chen, and Sudeep Rawal wrote, revised, and tested checkout and lane logic. Added scanned-cart review, checkout accuracy tracking, exact-cent item totals, and a model-level timeout guard. |
| `CheckoutSessionTest.java` | Nimai Garg and Siqi Chen wrote and revised the checkout and lane tests. Added coverage for sale totals and change, timeout during payment, and checkout accuracy. |
| `CheckoutView.java` | Siqi Chen introduced the checkout view. Sudeep Rawal wrote, revised, and tested its console display. Updated prompts, cart display, game summaries, and console spacing. |
| `Customer.java` | Nimai Garg, Siqi Chen, and Sudeep Rawal wrote and tested the customer model. Added day-based pricing and sale item generation for carts. |
| `CustomerTest.java` | Siqi Chen, Sudeep Rawal, and Nimai Garg wrote and tested the customer cases. |
| `EmptyQueueException.java` | Siqi Chen wrote and reviewed the queue exception. |
| `GameController.java` | Nimai Garg wrote, reviewed, and tested the controller. Sudeep Rawal updated timer and console flow. Added cart and calculator commands and tightened amount input. |
| `GroceryItem.java` | Siqi Chen wrote and tested the grocery item model. Added daily price increases and sale prices calculated in cents. |
| `GroceryItemTest.java` | Siqi Chen wrote and tested the grocery item cases. Added price rounding and sale display tests. |
| `GroceryLib.java` | Siqi Chen and Sudeep Rawal wrote and reviewed the grocery catalog. |
| `Main.java` | Siqi Chen, Sudeep Rawal, and Nimai Garg revised and tested the application entry point. |
| `Player.java` | Nimai Garg and Sudeep Rawal wrote, revised, and tested the player model. Added first-attempt checkout accuracy. |
| `Queue.java` | Nimai Garg and Siqi Chen wrote and tested the custom linked queue. |
| `QueueTest.java` | Siqi Chen and Sudeep Rawal wrote and tested the queue cases. |
| `ToolClass.java` | Nimai Garg wrote, reviewed, and tested the console helpers. |

## GenAI Usage Note
GenAI was used for revising a minor part of our checkoutView class.

Since D4: GenAI was also used to check with Codex by ChatGPT against the Deliverable 5 Instructions + Rubric and Project 3 Overview if anything was missing and what needs to be done to complete the project, so that we don't forget anything.
