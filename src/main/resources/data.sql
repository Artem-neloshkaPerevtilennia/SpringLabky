-- =================================================================
-- INITIAL DATA SEED FOR LIBRARY SERVICE
-- Using RANDOM_UUID() for H2
-- =================================================================

-- -----------------------------------------------------
-- Inserting Authors
-- -----------------------------------------------------
INSERT INTO AUTHORS (id, first_name, surname) VALUES
                                                  (RANDOM_UUID(), 'Frank', 'Herbert'),
                                                  (RANDOM_UUID(), 'Isaac', 'Asimov'),
                                                  (RANDOM_UUID(), 'Philip K.', 'Dick'),
                                                  (RANDOM_UUID(), 'C.S.', 'Lewis'),
                                                  (RANDOM_UUID(), 'Arthur C.', 'Clarke'),
                                                  (RANDOM_UUID(), 'George R.R.', 'Martin'),
                                                  (RANDOM_UUID(), 'J.K.', 'Rowling');

-- -----------------------------------------------------
-- Inserting Keywords
-- -----------------------------------------------------
INSERT INTO KEY_WORDS (id, word) VALUES
                                     (RANDOM_UUID(), 'Fantasy'),
                                     (RANDOM_UUID(), 'Dystopian'),
                                     (RANDOM_UUID(), 'Science Fiction'),
                                     (RANDOM_UUID(), 'Adventure'),
                                     (RANDOM_UUID(), 'Politics'),
                                     (RANDOM_UUID(), 'Cyberpunk'),
                                     (RANDOM_UUID(), 'Space Opera'),
                                     (RANDOM_UUID(), 'Magic'),
                                     (RANDOM_UUID(), 'High Fantasy'),
                                     (RANDOM_UUID(), 'Classic');

-- -----------------------------------------------------
-- Inserting Books
-- -----------------------------------------------------
INSERT INTO BOOKS (id, title, published_date) VALUES
                                                  (RANDOM_UUID(), 'Nineteen Eighty-Four', '1949-06-08'),
                                                  (RANDOM_UUID(), 'Dune', '1965-08-01'),
                                                  (RANDOM_UUID(), 'Foundation', '1951-06-01'),
                                                  (RANDOM_UUID(), 'Animal Farm', '1945-08-17'),
                                                  (RANDOM_UUID(), 'Do Androids Dream of Electric Sheep?', '1968-01-01'),
                                                  (RANDOM_UUID(), 'I, Robot', '1950-12-02'),
                                                  (RANDOM_UUID(), 'The Lion, the Witch and the Wardrobe', '1950-10-16'),
                                                  (RANDOM_UUID(), '2001: A Space Odyssey', '1968-04-03'),
                                                  (RANDOM_UUID(), 'A Game of Thrones', '1996-08-01'),
                                                  (RANDOM_UUID(), 'Harry Potter and the Philosopher''s Stone', '1997-06-26');
