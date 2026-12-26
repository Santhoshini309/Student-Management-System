# Changes

1. Student list Update button: added an edit form (Update.java doGet). It gave error 405.
2. Profile Update button: form now posts to updateStudent. It gave error 404.
3. Editing a student no longer replaces the logged-in user's session.
4. Student list no longer shows passwords. Edit forms no longer contain the current password; blank keeps it.
5. Login uses POST, so the password is not in the address bar.
6. Added LoginFilter.java: pages need a login (opening /profile without one crashed).
7. Deleting your own account now ends the session.
8. Duplicate ID on signup or add student shows a message instead of a blank page.
9. Signup fields are required. updateStudent.html now opens the edit form.
10. Added Html.java (safe display of typed text) and database.sql.

Not changed: passwords are stored as plain text, there are no admin/student permission checks,
anyone can sign up as Admin, delete uses a plain link, and there is no logout button.
