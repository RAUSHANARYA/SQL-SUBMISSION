# Write your MySQL query statement below
# Write your MySQL query statement below
SELECT P.product_name , S.YEAR,S.PRICE
FROM SALES S 
JOIN PRODUCT P 
ON S.PRODUCT_ID = P.PRODUCT_ID;