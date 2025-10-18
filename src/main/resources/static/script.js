// Fetch the availabel courses
function showCourses() {
    fetch("http://localhost:8080/vimacademy/courses")
    .then((response) => response.json())
    .then((courses) => {
        const dataTable = document.getElementById("courseTable");

        courses.forEach(course => {
            var row = `<tr>
            <td>${course.courseId}</td>
            <td>${course.courseName}</td>
            <td>${course.courseTrainer}</td>
            <td>${course.courseDuration}</td>
            </tr>`

            dataTable.innerHTML += row;
        });
    }); 
}

// Fetch the enrolled students
function showEnrolled() {
    fetch("http://localhost:8080/vimacademy/courses/enrolled")
    .then((students) => students.json())
    .then((students) => {
        const dataTable = document.getElementById("enrolledTable");

        students.forEach(student => {
            var row = `<tr>
            <td>${student.name}</td>
            <td>${student.emailId}</td>
            <td>${student.courseName}</td>
            </tr>`

            dataTable.innerHTML += row;
        });
    });
}