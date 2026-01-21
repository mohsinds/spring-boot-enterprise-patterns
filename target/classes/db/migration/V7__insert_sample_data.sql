-- Insert sample tenant
INSERT INTO tenants (id, name, status) VALUES (1, 'Acme Corp', 'ACTIVE')
ON DUPLICATE KEY UPDATE name=name;

-- Insert sample user (password: password123 - hash should be generated in production)
-- For demo: using BCrypt hash of "password123"
INSERT INTO users (id, tenant_id, email, password_hash, enabled) 
VALUES (1, 1, 'user@acme.com', '$2a$12$BEgHbiTyJcjNZNbQAXE8DOkuC7ukwus5gTFda0BHCMnAyqHNVCAwm', TRUE)
ON DUPLICATE KEY UPDATE email=email;

-- Assign role to user
INSERT INTO user_roles (user_id, role_id) 
SELECT 1, id FROM roles WHERE name = 'ROLE_USER'
ON DUPLICATE KEY UPDATE user_id=user_id;
