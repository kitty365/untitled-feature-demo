--- 1. GENRES ---
INSERT INTO genre (name) VALUES
('Afro'), ('Alternative'), ('Drum&Bass'), ('garage'), ('hiphop'), ('indie'),
('jazz'), ('K-Pop'), ('metal'), ('pop'), ('Punk'), ('R&B'),
('rock'), ('Soul'), ('techno'), ('UKG');

--- 2. ARTISTS ---
INSERT INTO artist (artist_name, email, password_hash, bio, profile_picture_url, is_admin, last_activity_check) VALUES
('Noemi', 'noemi@gmail.com', '$argon2id$v=19$m=16384,t=2,p=1$rwlw8RGNvNy8a5tBIbnUFQ$WVthAkqneXFt2ZL2sotFc3GOIb+catIJFtCrlzRPm98', 'your favorite UKG Girl. based in schaffhuse.', 'https://images.unsplash.com/photo-1470225620780-dba8ba36b745?q=80&w=2070&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D', false, CURRENT_TIMESTAMP()),
('Luna Bloom', 'luna@music.ch', '$argon2id$v=19$m=16384,t=2,p=1$N3p6cm00bnZ4dzY4M3A2Mg$v7O9YnPr6U8I0SOnzHBySAnlXy6unF/Tcl99KqO7X7w', 'dreamy alt-pop vibes aus zürich.', 'https://images.unsplash.com/photo-1619983081563-430f63602796?q=80&w=987&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D', false, CURRENT_TIMESTAMP()),
('void', 'void@echo.xyz', '$argon2id$v=19$m=16384,t=2,p=1$N3p6cm00bnZ4dzY4M3A2Mg$v7O9YnPr6U8I0SOnzHBySAnlXy6unF/Tcl99KqO7X7w', 'experimental noise from the suburbs.', 'https://images.unsplash.com/photo-1459749411175-04bf5292ceea?q=80&w=2070&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D', false, CURRENT_TIMESTAMP()),
('Lune.Digitale', 'lune@digitale.fr', '$argon2id$v=19$m=16384,t=2,p=1$N3p6cm00bnZ4dzY4M3A2Mg$v7O9YnPr6U8I0SOnzHBySAnlXy6unF/Tcl99KqO7X7w', 'french touch & digital nostalgia.', 'https://plus.unsplash.com/premium_photo-1681335986095-5a9585e77246?q=80&w=987&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D', false, CURRENT_TIMESTAMP()),
('Jonah Vez', 'jonah@synth.io', '$argon2id$v=19$m=16384,t=2,p=1$N3p6cm00bnZ4dzY4M3A2Mg$v7O9YnPr6U8I0SOnzHBySAnlXy6unF/Tcl99KqO7X7w', 'not a bot. probably. | synthwave', 'https://images.unsplash.com/photo-1499415479124-43c32433a620?q=80&w=2532&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D', false, CURRENT_TIMESTAMP()),
('Kyra Night', 'kyra@777.com', '$argon2id$v=19$m=16384,t=2,p=1$N3p6cm00bnZ4dzY4M3A2Mg$v7O9YnPr6U8I0SOnzHBySAnlXy6unF/Tcl99KqO7X7w', 'dark trap / phonk / 24-7.', 'https://images.unsplash.com/photo-1487180144351-b8472da7d491?q=80&w=2072&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D', false, CURRENT_TIMESTAMP()),
('NYKU', 'nyku@static.fm', '$argon2id$v=19$m=16384,t=2,p=1$N3p6cm00bnZ4dzY4M3A2Mg$v7O9YnPr6U8I0SOnzHBySAnlXy6unF/Tcl99KqO7X7w', 'shoegaze in 2026 is real.', 'https://images.unsplash.com/photo-1506157786151-b8491531f063?q=80&w=2070&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D', false, CURRENT_TIMESTAMP()),
('PaperBag', 'bag@pixel.ch', '$argon2id$v=19$m=16384,t=2,p=1$N3p6cm00bnZ4dzY4M3A2Mg$v7O9YnPr6U8I0SOnzHBySAnlXy6unF/Tcl99KqO7X7w', 'visualizer for your thoughts.', 'https://images.unsplash.com/photo-1477233534935-f5e6fe7c1159?q=80&w=2070&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D', false, CURRENT_TIMESTAMP()),
('Nova_99', 'nova99@space.de', '$argon2id$v=19$m=16384,t=2,p=1$N3p6cm00bnZ4dzY4M3A2Mg$v7O9YnPr6U8I0SOnzHBySAnlXy6unF/Tcl99KqO7X7w', 'SINGER // pop but make it spicy.', 'https://images.unsplash.com/photo-1445985543470-41fba5c3144a?q=80&w=2070&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D', false, CURRENT_TIMESTAMP()),
('Greezly', 'greezly@vibes.com', '$argon2id$v=19$m=16384,t=2,p=1$N3p6cm00bnZ4dzY4M3A2Mg$v7O9YnPr6U8I0SOnzHBySAnlXy6unF/Tcl99KqO7X7w', 'slowed + reverb specialist.', 'https://images.unsplash.com/photo-1484876065684-b683cf17d276?q=80&w=3087&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D', false, CURRENT_TIMESTAMP()),
('PixieNotion', 'pixie@archive.com', '$argon2id$v=19$m=16384,t=2,p=1$N3p6cm00bnZ4dzY4M3A2Mg$v7O9YnPr6U8I0SOnzHBySAnlXy6unF/Tcl99KqO7X7w', 'archiving the future.', 'https://images.unsplash.com/photo-1502773860571-211a597d6e4b?q=80&w=2070&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D', false, CURRENT_TIMESTAMP());

--- 3. ARTIST GENRES ---
INSERT INTO artist_genres (artist_id, genre_id)
SELECT a.id, g.id FROM artist a, genre g WHERE a.artist_name = 'Noemi' AND g.name IN ('UKG');

INSERT INTO artist_genres (artist_id, genre_id)
SELECT a.id, g.id FROM artist a, genre g WHERE a.artist_name = 'Luna Bloom' AND g.name IN ('UKG', 'techno', 'pop');

INSERT INTO artist_genres (artist_id, genre_id)
SELECT a.id, g.id FROM artist a, genre g WHERE a.artist_name = 'void' AND g.name IN ('Alternative', 'techno', 'metal');

INSERT INTO artist_genres (artist_id, genre_id)
SELECT a.id, g.id FROM artist a, genre g WHERE a.artist_name = 'Lune.Digitale' AND g.name IN ('garage', 'Soul');

INSERT INTO artist_genres (artist_id, genre_id)
SELECT a.id, g.id FROM artist a, genre g WHERE a.artist_name = 'Jonah Vez' AND g.name IN ('UKG', 'techno', 'pop', 'Drum&Bass');

INSERT INTO artist_genres (artist_id, genre_id)
SELECT a.id, g.id FROM artist a, genre g WHERE a.artist_name = 'Kyra Night' AND g.name IN ('hiphop', 'R&B');

INSERT INTO artist_genres (artist_id, genre_id)
SELECT a.id, g.id FROM artist a, genre g WHERE a.artist_name = 'NYKU' AND g.name IN ('indie', 'Punk', 'rock');

INSERT INTO artist_genres (artist_id, genre_id)
SELECT a.id, g.id FROM artist a, genre g WHERE a.artist_name = 'PaperBag' AND g.name = 'jazz';

INSERT INTO artist_genres (artist_id, genre_id)
SELECT a.id, g.id FROM artist a, genre g WHERE a.artist_name = 'Nova_99' AND g.name IN ('UKG', 'techno', 'K-Pop', 'pop');

INSERT INTO artist_genres (artist_id, genre_id)
SELECT a.id, g.id FROM artist a, genre g WHERE a.artist_name = 'Greezly' AND g.name IN ('Soul', 'Afro');

INSERT INTO artist_genres (artist_id, genre_id)
SELECT a.id, g.id FROM artist a, genre g WHERE a.artist_name = 'PixieNotion' AND g.name IN ('Alternative', 'indie');

--- 4. SPACES ---
INSERT INTO space (title, description, created_at) VALUES
('The Archivists', 'Because we hold history in our hands.', CURRENT_TIMESTAMP()),
('Late Night Session', 'Noemi x Luna lofi collab.', CURRENT_TIMESTAMP()),
('Bass & Garage HQ', 'For the heavy hitters.', CURRENT_TIMESTAMP());

--- 5. SPACE MEMBERS ---
INSERT INTO space_members (space_id, artist_id)
SELECT s.id, a.id FROM space s, artist a WHERE s.title = 'The Archivists' AND a.artist_name IN ('Noemi', 'NYKU', 'Jonah Vez');

INSERT INTO space_members (space_id, artist_id)
SELECT s.id, a.id FROM space s, artist a WHERE s.title = 'Late Night Session' AND a.artist_name IN ('PaperBag', 'Noemi', 'Luna Bloom', 'void');

--- 6. MESSAGES ---
INSERT INTO message (content, sent_at, sender_id, space_id)
SELECT 'hey noemi, hab die vocals fertig! sag mir was du denkst!', CURRENT_TIMESTAMP(), a.id, s.id
FROM artist a, space s WHERE a.artist_name = 'PaperBag' AND s.title = 'Late Night Session';

INSERT INTO message (content, sent_at, sender_id, space_id)
SELECT 'mega cool danke!', CURRENT_TIMESTAMP(), a.id, s.id
FROM artist a, space s WHERE a.artist_name = 'Luna Bloom' AND s.title = 'Late Night Session';

--- 7. FEED POSTS ---
INSERT INTO posts (artist_id, title, lyrics, location_name, latitude, longitude, created_at)
SELECT id, 'Morning Coffee & the loudest beats',
'I pay 4 bucks every morning, while tuning down my music to converse casually with the barista. Today I turned it up by mistake - and that is when the beat dropped!',
'Zürich HB', 47.3779, 8.5402, CURRENT_TIMESTAMP()
FROM artist WHERE artist_name = 'Noemi';

INSERT INTO posts (artist_id, title, lyrics, location_name, latitude, longitude, created_at)
SELECT id, 'Midnight City',
'walking alone in THIS city is not for the faint hearted. But at night, if you listen closely... you might hear something like I did.',
'Berlin', 52.5200, 13.4050, CURRENT_TIMESTAMP()
FROM artist WHERE artist_name = 'Luna Bloom';
