# Lost & Found App

Goal: a simple board where students report lost and found items and mark them as returned.
Users: Colman students who lose or find things on campus.

An item has a title, an id, a contact phone, a location and a returned status.

## Must have
1. **Items list:** every item, newest first. A row shows the picture, title, id and a returned checkbox. Tapping the checkbox changes the status. Tapping the row opens the details.
2. **New item:** a form with all the fields. Every item uses the same static picture.
3. **Item details:** all the fields of the selected item, and an Edit button.
4. **Edit item:** change any field, including the id, or delete the item after a confirmation.
5. **Look:** the four screens follow the wireframe in the assignment. Its menu dots are left out, because the app has no menu.
6. **Languages:** English and Hebrew. What the user typed stays as typed.

The app starts with four sample items. The data is gone when the app closes.

## Acceptance
1. Save with an empty field: an error shows on the field and nothing is saved.
2. Save an id that another item uses: an error shows on the id.
3. Change an id: the details and the list show the new id, and there is still one item.
4. Delete: the app asks first, then returns to the list, and the item is gone.
5. Rotate: the typed text and the open dialog stay.
6. Delete every item: the list shows a message.
7. Dark mode, Hebrew, font size 200% and a 320 dp phone: everything is readable and nothing is cut.
8. Type in a form in landscape: the field stays visible above the keyboard.

## Out of scope
Camera, gallery, login, network, a real database, search, a menu.

Done when: it builds, it runs, every acceptance check passes, and both of us can explain every line.
