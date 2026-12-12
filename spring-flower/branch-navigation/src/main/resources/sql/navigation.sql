-- 地图找房数据初始化脚本（PostgreSQL）
-- 原 tb_district.redis.txt、tb_house.redis.txt 中的 RedisJSON 数据转换为关系表数据

CREATE TABLE IF NOT EXISTS tb_district
(
    id        VARCHAR(32) PRIMARY KEY,
    name      VARCHAR(64)    NOT NULL,
    code      INTEGER        NOT NULL UNIQUE,
    longitude NUMERIC(10, 6) NULL,
    latitude  NUMERIC(10, 6) NULL
);

COMMENT ON TABLE tb_district IS '行政区';
COMMENT ON COLUMN tb_district.id IS '行政区ID';
COMMENT ON COLUMN tb_district.name IS '行政区名称';
COMMENT ON COLUMN tb_district.code IS '行政区编号';
COMMENT ON COLUMN tb_district.longitude IS '中心点经度';
COMMENT ON COLUMN tb_district.latitude IS '中心点纬度';

CREATE TABLE IF NOT EXISTS tb_house
(
    id                   VARCHAR(32) PRIMARY KEY,
    title                VARCHAR(255)   NULL,
    price                NUMERIC(10, 2) NULL,
    longitude            NUMERIC(12, 9) NULL,
    latitude             NUMERIC(12, 9) NULL,
    district_code        INTEGER        NULL,
    community_id         VARCHAR(32)    NULL,
    business_circle_code INTEGER        NULL,
    created              BIGINT         NULL
);

COMMENT ON TABLE tb_house IS '房源';
COMMENT ON COLUMN tb_house.id IS '房源ID';
COMMENT ON COLUMN tb_house.title IS '房源标题';
COMMENT ON COLUMN tb_house.price IS '房源价格';
COMMENT ON COLUMN tb_house.longitude IS '房源经度';
COMMENT ON COLUMN tb_house.latitude IS '房源纬度';
COMMENT ON COLUMN tb_house.district_code IS '所属行政区编号';
COMMENT ON COLUMN tb_house.community_id IS '所属小区ID';
COMMENT ON COLUMN tb_house.business_circle_code IS '所属商圈编号';
COMMENT ON COLUMN tb_house.created IS '创建时间戳';

CREATE INDEX IF NOT EXISTS idx_house_district_code ON tb_house (district_code);

INSERT INTO tb_district (id, name, code, longitude, latitude)
VALUES ('60dc19e70ab5dd76ece3e23f', '崇明', 1016, 121.397580, 31.622780),
       ('60dc19e70ab5dd76ece3e240', '奉贤', 1015, 121.474120, 30.917900),
       ('60dc19e70ab5dd76ece3e241', '青浦', 1014, 121.124170, 31.149740),
       ('60dc19e80ab5dd76ece3e242', '松江', 1013, 121.228790, 31.032220),
       ('60dc19e80ab5dd76ece3e243', '金山', 1012, 121.341640, 30.741630),
       ('60dc19e80ab5dd76ece3e244', '浦东', 1011, 121.544700, 31.222490),
       ('60dc19e80ab5dd76ece3e245', '嘉定', 1010, 121.265500, 31.374730),
       ('60dc19e80ab5dd76ece3e246', '宝山', 1009, 121.489100, 31.404500),
       ('60dc19e80ab5dd76ece3e247', '闵行', 1008, 121.381620, 31.112460),
       ('60dc19e80ab5dd76ece3e248', '杨浦', 1007, 121.526000, 31.259500),
       ('60dc19e80ab5dd76ece3e249', '虹口', 1006, 121.481620, 31.277880),
       ('60dc19e80ab5dd76ece3e24a', '普陀', 1005, 121.397030, 31.249510),
       ('60dc19e80ab5dd76ece3e24b', '静安', 1004, 121.444400, 31.228840),
       ('60dc19e80ab5dd76ece3e24c', '长宁', 1003, 121.424620, 31.220360),
       ('60dc19e80ab5dd76ece3e24d', '徐汇', 1002, 121.436760, 31.188310),
       ('60dc19e80ab5dd76ece3e24e', '黄浦', 1001, 121.492950, 31.223370);

INSERT INTO tb_house (id, title, price, longitude, latitude, district_code, community_id, business_circle_code, created)
VALUES ('60dd663615fae76aa8ea4a19', '堡镇中路249号房源0', 813, 121.627578778, 31.545245418, 1016, '60dd2b57e22c2c443a0be495', 101601,
        1625122358497),
       ('60dd663615fae76aa8ea4a1a', '堡镇中路249号房源1', 466, 121.627578778, 31.545245418, 1016, '60dd2b57e22c2c443a0be495', 101601,
        1625122358569),
       ('60dd663615fae76aa8ea4a1b', '堡镇中路249号房源2', 261, 121.627578778, 31.545245418, 1016, '60dd2b57e22c2c443a0be495', 101601,
        1625122358572),
       ('60dd663615fae76aa8ea4a1c', '堡镇中路249号房源3', 1850, 121.627578778, 31.545245418, 1016, '60dd2b57e22c2c443a0be495', 101601,
        1625122358575),
       ('60dd663615fae76aa8ea4a1d', '通富路70号房源0', 1506, 121.622124205, 31.542338529, 1016, '60dd2b58e22c2c443a0be496', 101601,
        1625122358578),
       ('60dd663615fae76aa8ea4a1e', '通富路70号房源1', 1352, 121.622124205, 31.542338529, 1016, '60dd2b58e22c2c443a0be496', 101601,
        1625122358581),
       ('60dd663615fae76aa8ea4a1f', '通富路70号房源2', 1131, 121.622124205, 31.542338529, 1016, '60dd2b58e22c2c443a0be496', 101601,
        1625122358584),
       ('60dd663615fae76aa8ea4a20', '通富路70号房源3', 1158, 121.622124205, 31.542338529, 1016, '60dd2b58e22c2c443a0be496', 101601,
        1625122358587),
       ('60dd663615fae76aa8ea4a21', '堡镇南路84号房源0', 1403, 121.617475607, 31.531199990, 1016, '60dd2b58e22c2c443a0be497', 101601,
        1625122358589),
       ('60dd663615fae76aa8ea4a22', '堡镇南路84号房源1', 539, 121.617475607, 31.531199990, 1016, '60dd2b58e22c2c443a0be497', 101601,
        1625122358591);
