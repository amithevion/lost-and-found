# Lost & Found App

Goal: a simple board where students report lost and found items and mark them as returned.

An item has an id, a title, a contact phone, a location and a returned status.

## Must have
1. **Items list:** every item, newest first. A row shows the picture, title, id and a returned checkbox. Tapping the checkbox changes the status. Tapping the row opens the details.
2. **New item:** a form with all the fields. Every item uses the same static picture.
3. **Item details:** all the fields of the selected item, and an Edit button.
4. **Edit item:** change any field, including the id, or delete the item after a confirmation.

## Decisions
- Each screen is its own Activity, opened with an `Intent` that carries the item's id, never the item.
- The data is one in-memory `ItemStore` shared by the four Activities. It is gone when the app closes. It holds no `Context`.
- The app starts with four sample items.
- The design follows the four-screen wireframe in the assignment. Its menu dots are only drawn, because the app has no menu.
- English and Hebrew. What the user typed stays as typed.

## Acceptance
1. All text fields are required. An error shows on the field and nothing is saved.
2. An id is unique. Saving an id that another item uses shows an error.
3. After an id change, the details and the list show the new id, and there is still one item.
4. After a delete, the app returns to the list and the item is gone.
5. Rotation keeps the typed text and the open dialog.
6. If the item no longer exists, the details and edit screens say so and do not crash.
7. An empty list shows a message.
8. Readable in dark mode, in Hebrew and at font size 200%.

## Out of scope
Camera, gallery, login, network, a real database, search, asking before discarding a form.

Done when: `./gradlew assembleDebug` and `./gradlew test` pass, and both of us can explain every line.
