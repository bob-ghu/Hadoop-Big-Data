CREATE TABLE rel_code_name (
	IDKey INT PRIMARY KEY AUTO_INCREMENT, lng_code VARCHAR(255), lng_name VARCHAR(255),
	FOREIGN KEY (lng_code) REFERENCES lng_id(lng_code),
	FOREIGN KEY (lng_name) REFERENCES lng_name(lng_name)
);

CREATE TABLE rel_code_st (
	IDKey INT PRIMARY KEY AUTO_INCREMENT, lng_code VARCHAR(255), lng_st VARCHAR(255),
	FOREIGN KEY (lng_code) REFERENCES lng_id(lng_code),
	FOREIGN KEY (lng_st) REFERENCES lng_st(lng_st)
);

CREATE TABLE rel_code_synonym (
	IDKey INT PRIMARY KEY AUTO_INCREMENT, lng_code VARCHAR(255), lng_synonym VARCHAR(255),
	FOREIGN KEY (lng_code) REFERENCES lng_id(lng_code),
	FOREIGN KEY (lng_synonym) REFERENCES lng_synonym(lng_synonym)
);

CREATE TABLE rel_code_thl (
	IDKey INT PRIMARY KEY AUTO_INCREMENT, lng_code VARCHAR(255), lng_thl VARCHAR(255),
	FOREIGN KEY (lng_code) REFERENCES lng_id(lng_code),
	FOREIGN KEY (lng_thl) REFERENCES lng_thl(lng_thl)
);

CREATE TABLE rel_code_thp (
	IDKey INT PRIMARY KEY AUTO_INCREMENT, lng_code VARCHAR(255), lng_thp VARCHAR(255),
	FOREIGN KEY (lng_code) REFERENCES lng_id(lng_code),
	FOREIGN KEY (lng_thp) REFERENCES lng_thp(lng_thp)
);

LOAD DATA INFILE '/home/training/Assignment2/rel/rel_code_name/part-r-00000'
INTO TABLE rel_code_name FIELDS TERMINATED BY '\t' LINES TERMINATED BY '\n' (lng_code, lng_name);
LOAD DATA INFILE '/home/training/Assignment2/rel/rel_code_st/part-r-00000'
INTO TABLE rel_code_st FIELDS TERMINATED BY '\t' LINES TERMINATED BY '\n' (lng_code, lng_st);
LOAD DATA INFILE '/home/training/Assignment2/rel/rel_code_synonym/part-r-00000'
INTO TABLE rel_code_synonym FIELDS TERMINATED BY '\t' LINES TERMINATED BY '\n' (lng_code, lng_synonym);
LOAD DATA INFILE '/home/training/Assignment2/rel/rel_code_thl/part-r-00000'
INTO TABLE rel_code_thl FIELDS TERMINATED BY '\t' LINES TERMINATED BY '\n' (lng_code, lng_thl);
LOAD DATA INFILE '/home/training/Assignment2/rel/rel_code_thp/part-r-00000'
INTO TABLE rel_code_thp FIELDS TERMINATED BY '\t' LINES TERMINATED BY '\n' (lng_code, lng_thp);