CREATE DATABASE indigenous;
USE indigenous;

CREATE TABLE lng_id (
  lng_code VARCHAR(255) PRIMARY KEY, 
  a_lng_lat VARCHAR(255), 
  a_lng_lng VARCHAR(255), 
  lng_url VARCHAR(255)
);
CREATE TABLE lng_name (lng_name VARCHAR(255) PRIMARY KEY);
CREATE TABLE lng_st (lng_st VARCHAR(255) PRIMARY KEY);
CREATE TABLE lng_synonym (lng_synonym VARCHAR(255) PRIMARY KEY);
CREATE TABLE lng_thl (lng_thl VARCHAR(255) PRIMARY KEY);
CREATE TABLE lng_thp (lng_thp VARCHAR(255) PRIMARY KEY);

LOAD DATA INFILE '/home/training/Assignment2/lng/lng_id/part-m-00000' INTO TABLE lng_id FIELDS TERMINATED BY '\t' LINES TERMINATED BY '\n';
LOAD DATA INFILE '/home/training/Assignment2/lng/lng_name/part-r-00000' INTO TABLE lng_name FIELDS TERMINATED BY '\t' LINES TERMINATED BY '\n';
LOAD DATA INFILE '/home/training/Assignment2/lng/lng_st/part-r-00000' INTO TABLE lng_st FIELDS TERMINATED BY '\t' LINES TERMINATED BY '\n';
LOAD DATA INFILE '/home/training/Assignment2/lng/lng_synonym/part-r-00000' INTO TABLE lng_synonym FIELDS TERMINATED BY '\t' LINES TERMINATED BY '\n';
LOAD DATA INFILE '/home/training/Assignment2/lng/lng_thl/part-r-00000' INTO TABLE lng_thl FIELDS TERMINATED BY '\t' LINES TERMINATED BY '\n';
LOAD DATA INFILE '/home/training/Assignment2/lng/lng_thp/part-r-00000' INTO TABLE lng_thp FIELDS TERMINATED BY '\t' LINES TERMINATED BY '\n';