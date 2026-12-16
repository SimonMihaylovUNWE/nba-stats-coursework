-- База данни nbastats за курсовата работа (NBA статистика на играчи)
CREATE DATABASE nbastats COLLATE Cyrillic_General_CI_AS;
GO
USE nbastats;
GO
CREATE TABLE players (
    id       int         NOT NULL PRIMARY KEY,
    name     varchar(50) NOT NULL,
    team     varchar(3)  NULL,
    position varchar(5)  NULL,
    games    int         NULL,
    ppg      float       NULL,   -- точки на мач
    rpg      float       NULL,   -- борби на мач
    apg      float       NULL    -- асистенции на мач
);
GO
-- Средни стойности за сезон 2024-25 (източник: Basketball Reference)
INSERT INTO players VALUES
(1,  'Shai Gilgeous-Alexander', 'OKC', 'PG', 76, 32.7, 5.0, 6.4),
(2,  'Giannis Antetokounmpo',   'MIL', 'PF', 67, 30.4, 11.9, 6.5),
(3,  'Nikola Jokic',            'DEN', 'C',  70, 29.6, 12.7, 10.2),
(4,  'Luka Doncic',             'LAL', 'PG', 50, 28.2, 8.2, 7.7),
(5,  'Anthony Edwards',         'MIN', 'SG', 79, 27.6, 5.7, 4.5),
(6,  'Jayson Tatum',            'BOS', 'PF', 72, 26.8, 8.7, 6.0),
(7,  'Kevin Durant',            'PHO', 'PF', 62, 26.6, 6.0, 4.2),
(8,  'Tyrese Maxey',            'PHI', 'PG', 52, 26.3, 3.3, 6.1),
(9,  'Cade Cunningham',         'DET', 'PG', 70, 26.1, 6.1, 9.1),
(10, 'Jalen Brunson',           'NYK', 'PG', 65, 26.0, 2.9, 7.3),
(11, 'Paolo Banchero',          'ORL', 'PF', 46, 25.9, 7.5, 4.8),
(12, 'Devin Booker',            'PHO', 'SG', 75, 25.6, 4.1, 7.1),
(13, 'LaMelo Ball',             'CHO', 'PG', 47, 25.2, 4.9, 7.4),
(14, 'Damian Lillard',          'MIL', 'PG', 58, 24.9, 4.7, 7.1),
(15, 'Anthony Davis',           'DAL', 'C',  51, 24.7, 11.6, 3.5),
(16, 'Kyrie Irving',            'DAL', 'SG', 50, 24.7, 4.8, 4.6),
(17, 'Zion Williamson',         'NOP', 'PF', 30, 24.6, 7.2, 5.3),
(18, 'Stephen Curry',           'GSW', 'PG', 70, 24.5, 4.4, 6.0),
(19, 'LeBron James',            'LAL', 'SF', 70, 24.4, 7.8, 8.2),
(20, 'Karl-Anthony Towns',      'NYK', 'C',  72, 24.4, 12.8, 3.1);
GO
