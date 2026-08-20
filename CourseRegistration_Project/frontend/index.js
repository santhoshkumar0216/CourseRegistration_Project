function courseDetail(){
    fetch("http://localhost:8080/courses")
        .then(response => response.json())
        .then(courses => {

            let table = document.getElementById("courseDetails");

            courses.forEach(course => {

                let row = `
                    <tr>
                        <td>${course.course_id}</td>
                        <td>${course.Course_name}</td>
                        <td>${course.trainer}</td>
                        <td>${course.duration}</td>
                    </tr>
                `;

                table.innerHTML += row;
            });

        })
    
};


function studentsDetail(){
    fetch("http://localhost:8080/courses/enrolled")
        .then(response => response.json())
        .then(courses => {

            let table = document.getElementById("studentsDetails");

            courses.forEach(course => {

                let row = `
                    <tr>
                        <td>${course.name}</td>
                        <td>${course.emailID}</td>
                        <td>${course.courseName}</td>
                        
                    </tr>
                `;

                table.innerHTML += row;
            });

        })
    
};

