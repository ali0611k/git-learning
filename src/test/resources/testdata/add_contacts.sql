    INSERT INTO images(user_id,uuid)
    VALUES(1,'0a5a28ca-e960-420c-af53-50e6f6e80bf2');

    INSERT INTO cvs (id, uuid, user_id, name, surname, country_id, position_id, city, is_ready_to_relocate,
                     is_ready_for_remote_work, image_id, status)
    VALUES (1, '0a5a28ca-e960-420c-af53-50e6f6e80bf2', 1, 'testName', 'testSurname', 1, 1, 'Gomel', true, true, null,
    'DRAFT');

    INSERT INTO contacts (cv_id,phone_code_id,phone_number,email,skype,linkedin,portfolio_link)
    VALUES (1,7,'291112233','user@gmail.com','live:irina_18','https://www.linkedin.com/example','https://www.example.com/');
