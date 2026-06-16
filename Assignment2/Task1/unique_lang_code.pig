-- Load dataset using tab delimiter
data = LOAD 'austlang_dataset_nh.txt' USING PigStorage('\t') AS (language_code:chararray, language_name:chararray, language_synonym:chararray, thesaurus_heading_language:chararray, thesaurus_heading_people:chararray, approximate_latitude_of_language_variety:chararray, approximate_longitude_of_language_variety:chararray, state_territory:chararray, uri:chararray);

codes = FOREACH data GENERATE language_code; -- Extract only language_code column

grouped = GROUP codes BY language_code; -- Group by language_code to check duplicates
counted = FOREACH grouped GENERATE group AS language_code, COUNT(codes) AS occurrences; -- Count occurrences of each code

duplicates = FILTER counted BY occurrences > 1; -- Select codes that appear more than once
DUMP duplicates; -- Output duplicates only (expected to be empty if unique)