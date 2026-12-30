INSERT INTO personal_info (first_name, last_name, title, profile_description, profile_image_url, years_of_experience, email, phone, linkedin_url, github_url) VALUES
('Omar Yoval', 'Aviles', 'Full Stack Developer Jr.', 'Estudiante de Ingeniería en Tecnologías de la Información, enfocado en el desarrollo backend con Java, Spring Boot y C# .NET. Cuento con experiencia académica en desarrollo de aplicaciones web, APIs REST, bases de datos y tecnologías frontend como React. Me interesa construir soluciones de software funcionales, escalables y orientadas a resolver problemas reales.', 'https://res.cloudinary.com/dkn2zr8gb/image/upload/v1798074023/PromeTech.png', 0, 'omar.yoval@example.com', '', '', 'https://github.com/Yoval128');

INSERT INTO skills (name, level_percentage, icon_class, personal_info_id) VALUES
('Java', 75, 'img/logos/java.png', 1),
('GitHub', 85, 'img/logos/github.png', 1),
('MySQL', 80, 'img/logos/servidor-sql.png', 1),
('HTML', 90, 'img/logos/html-5.png', 1),
('CSS', 85, 'img/logos/css-3.png', 1),
('JavaScript', 85, 'img/logos/js.png', 1),
('C#', 75, 'img/logos/c-sharp.png', 1);

INSERT INTO educations (degree, institution, start_date, end_date, description, personal_info_id) VALUES
('Ingeniería en Tecnologías de la Información, Área Desarrollo y Gestión de Software', 'Universidad Tecnológica del Valle de Toluca (UTVT)', '2024-01-01', NULL, 'Formación en ingeniería de software, desarrollo de aplicaciones multiplataforma, bases de datos, APIs y gestión de proyectos de software.', 1),
('Técnico Superior Universitario en Tecnologías de la Información, Área Desarrollo de Software Multiplataforma', 'Universidad Tecnológica del Valle de Toluca (UTVT)', '2023-01-01', '2025-12-31', 'Formación en desarrollo de software multiplataforma, programación, bases de datos y tecnologías web y móviles.', 1);

INSERT INTO experiences (job_title, company_name, start_date, end_date, description, personal_info_id) VALUES
('Estudiante Dual - Desarrollo de Software', 'Instituto Universitario Franco Inglés de México (IUFIM)', '2025-09-01', NULL, 'Participación en actividades de análisis de requerimientos, documentación técnica, modelado UML y desarrollo de soluciones de software utilizando tecnologías como .NET 8 y SQL Server.', 1),
('Capturista de Datos', 'Financiera Independencia', '2022-10-01', '2023-08-31', 'Captura, revisión y gestión de información, asegurando la precisión y organización de los registros.', 1);
INSERT INTO projects (title, description, image_url, project_url, personal_info_id) VALUES
('Portfolio Personal', 'Portafolio web desarrollado con React, TypeScript y Tailwind CSS para presentar mi perfil profesional, habilidades, experiencia y proyectos de desarrollo de software.', 'img/projects/portafolio.jpg', 'https://github.com/Yoval128', 1),
('Protección Documental IoT', 'Sistema de gestión y protección documental que integra una aplicación móvil desarrollada con React Native, un backend con Node.js y dispositivos ESP32 con tecnología RFID para controlar el acceso a documentos mediante roles de usuario.', 'img/projects/proteccion-documental.jpg', 'https://github.com/Yoval128', 1);

INSERT INTO users (username, password, enabled) VALUES ('admin', '$2a$10$GYlKpAMz0WsPP2QA8nrO3uJswWvfVdPLQvpzAvxeBXOlxOqz0FHd6',TRUE);