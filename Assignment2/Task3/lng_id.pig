-- Load dataset using tab delimiter
data = LOAD 'austlang_dataset_nh.txt' USING PigStorage('\t') AS (lng_code:chararray, lng_name:chararray, lng_synonym:chararray, lng_thl:chararray, lng_thp:chararray, a_lng_lat:chararray, a_lng_lng:chararray, lng_st:chararray, lng_url:chararray); -- Load .txt file's Data with \tab delimiter, arrange data into columns, store into 'data' table.

lng_id = FOREACH data GENERATE lng_code, a_lng_lat, a_lng_lng, lng_url; -- Project only the columns needed for lng_id table

-- Store the resulting relation into output directory in tab-delimited format
STORE lng_id INTO 'lng_id' USING PigStorage('\t');