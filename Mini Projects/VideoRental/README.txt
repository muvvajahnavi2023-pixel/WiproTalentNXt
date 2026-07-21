Project 2 - Video Rental Inventory System (Java)
=================================================

Files:
    Video.java         - the Video class (name, checkout status, rating)
    VideoStore.java     - the VideoStore class (holds a Video[] array, add/checkout/return/rate/list)
    VideoLaucher.java   - contains main(), runs the interactive menu

How to compile:
    javac Video.java VideoStore.java VideoLaucher.java

How to run:
    java VideoLaucher

Note: no JDK compiler (javac) was available in the sandbox used to
generate this project, so it could not be compiled and run live here.
The code was written and reviewed carefully to match the class
design and sample menu/output in the assignment - please compile
and run it on your machine to confirm.

Sample menu flow (matches the assignment's expected transcript):
    1. Add Videos
    2. Check Out Video
    3. Return Video
    4. Receive Rating
    5. List Inventory
    6. Exit

Two videos ("Matrix" and "Inception") are pre-loaded on startup so
the inventory isn't empty the first time you list it.

Discussion answers (from the assignment):
- A "videoID" member variable would help distinguish between
  multiple copies of the same title, and would let checkout/return
  target an exact copy instead of matching by name (which breaks
  if two videos share a title).
- A simple auto-generation approach: keep a static counter in the
  Video class that increments every time a new Video is constructed,
  and assign that value as the videoID.
- Other UX improvements: case-insensitive/trimmed name matching
  (already included here), confirming before duplicate adds,
  showing an "available copies" count, and validating rating input
  is within a defined range (e.g. 1-10).
