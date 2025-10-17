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