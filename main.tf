terraform {
  required_providers {
    aws = {
      source  = "hashicorp/aws"
      version = "~> 5.0"
    }
  }
}

provider "aws" {
  region     = "eu-central-1"
}

resource "aws_security_group" "todo_sg" {
  name        = "todo-list-security-group"
  description = "Allow SSH and Spring Boot traffic"

  # Dışarıdan Sunucuya Gelen Trafik (Ingress)
  ingress {
    description = "SSH from anywhere"
    from_port   = 22
    to_port     = 22
    protocol    = "tcp"
    cidr_blocks = ["0.0.0.0/0"] # Her yerden SSH bağlantısına izin ver
  }

  ingress {
    description = "Spring Boot API"
    from_port   = 8080
    to_port     = 8080
    protocol    = "tcp"
    cidr_blocks = ["0.0.0.0/0"] # Her yerden 8080 portuna istek atılabilsin
  }

  # Sunucudan Dışarıya Giden Trafik (Egress - Örn: internetten paket indirmek için)
  egress {
    from_port   = 0
    to_port     = 0
    protocol    = "-1" # Tüm protokollere izin ver
    cidr_blocks = ["0.0.0.0/0"]
  }
}

resource "aws_key_pair" "todo_auth" {
  key_name   = "todolist-key"
  public_key = file("~/.ssh/id_ed25519.pub") # Oluşturduğumuz public anahtarın yolu
}

resource "aws_instance" "todo_server" {
  ami           = "ami-0084a47cc718c111a" # Frankfurt bölgesindeki güncel Ubuntu 24.04 LTS ID'si
  instance_type = "t2.micro"             # Ücretsiz paket kapsamındaki sunucu tipi

  # Yukarıda oluşturduğumuz güvenlik grubunu bu sunucuya bağlıyoruz
  vpc_security_group_ids = [aws_security_group.todo_sg.id]
  key_name               = aws_key_pair.todo_auth.key_name
  tags = {
    Name = "Todo-List-DevOps-Server"
  }
}

# İşlem bittiğinde sunucunun IP adresini terminale yazdırmak için çıktı bloğu
output "server_public_ip" {
  value       = aws_instance.todo_server.public_ip
  description = "Sunucunun internete acik IP adresi"
}