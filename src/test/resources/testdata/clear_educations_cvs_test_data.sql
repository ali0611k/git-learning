DELETE
FROM main_educations
WHERE cv_id IN (SELECT id FROM cvs);
DELETE
FROM courses
WHERE cv_id IN (SELECT id FROM cvs);
DELETE
FROM cvs
WHERE id = 1;