# Postman API Test Samples

## 1. Tạo sản phẩm mới (POST)

### Endpoint
```
POST http://localhost:8080/api/products
```

### Headers
```
Content-Type: application/json
```

### Sample JSON 1 - Sản phẩm 1
```json
{
  "name": "Paracetamol 500mg",
  "sku": "PARA-500-001",
  "importPrice": 2500.00,
  "sellPrice": 5500.00,
  "stockQuantity": 100
}
```

### Sample JSON 2 - Sản phẩm 2
```json
{
  "name": "Amoxicillin 250mg",
  "sku": "AMOX-250-002",
  "importPrice": 3000.00,
  "sellPrice": 7500.00,
  "stockQuantity": 50
}
```

### Sample JSON 3 - Sản phẩm 3
```json
{
  "name": "Ibuprofen 200mg",
  "sku": "IBUP-200-003",
  "importPrice": 1500.00,
  "sellPrice": 4500.00,
  "stockQuantity": 75
}
```

### Sample JSON 4 - Sản phẩm 4
```json
{
  "name": "Vitamin C 1000mg",
  "sku": "VITC-1000-004",
  "importPrice": 5000.00,
  "sellPrice": 12000.00,
  "stockQuantity": 200
}
```

### Sample JSON 5 - Sản phẩm 5
```json
{
  "name": "Aspirin 100mg",
  "sku": "ASPR-100-005",
  "importPrice": 1000.00,
  "sellPrice": 3000.00,
  "stockQuantity": 150
}
```

---

## 2. Lấy sản phẩm theo ID (GET)

### Endpoint
```
GET http://localhost:8080/api/products/{id}
```

### Ví dụ
```
GET http://localhost:8080/api/products/1
```

---

## Response Example (Sau khi tạo sản phẩm)
```json
{
  "id": 1,
  "name": "Paracetamol 500mg",
  "sku": "PARA-500-001",
  "importPrice": 2500.00,
  "sellPrice": 5500.00,
  "stockQuantity": 100,
  "createdAt": "2026-07-07T10:30:00",
  "updatedAt": "2026-07-07T10:30:00"
}
```

---

## Hướng dẫn Test trong Postman

1. **Mở Postman** và tạo request mới
2. **Chọn method:** POST
3. **Nhập URL:** http://localhost:8080/api/products
4. **Vào tab "Body"**
5. **Chọn "raw" và "JSON"**
6. **Copy một trong những sample JSON ở trên vào**
7. **Click "Send"**
8. **Kết quả:** Sẽ nhận lại status 201 (Created) cùng với object sản phẩm đã tạo bao gồm ID

---

## Curl Commands (Alternative)

```bash
# Sample 1
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Paracetamol 500mg","sku":"PARA-500-001","importPrice":2500.00,"sellPrice":5500.00,"stockQuantity":100}'

# Sample 2
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Amoxicillin 250mg","sku":"AMOX-250-002","importPrice":3000.00,"sellPrice":7500.00,"stockQuantity":50}'
```

