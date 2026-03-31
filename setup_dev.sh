#!/bin/bash

# Development Environment Setup Script
# Run this script to set up your development environment

echo "🚌 Smart College Transport - Development Setup"
echo "=============================================="

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Check if Node.js is installed
if ! command -v node &> /dev/null; then
    echo -e "${RED}❌ Node.js is not installed. Please install Node.js first.${NC}"
    echo "Visit: https://nodejs.org/"
    exit 1
fi

# Check if Firebase CLI is installed
if ! command -v firebase &> /dev/null; then
    echo -e "${YELLOW}⚠️  Firebase CLI not found. Installing...${NC}"
    npm install -g firebase-tools
fi

# Check if user is logged in to Firebase
if ! firebase projects:list &> /dev/null; then
    echo -e "${YELLOW}⚠️  Please login to Firebase:${NC}"
    firebase login
fi

echo -e "${BLUE}📋 Setting up project...${NC}"

# Install Cloud Functions dependencies
echo -e "${BLUE}📦 Installing Cloud Functions dependencies...${NC}"
cd functions
npm install
cd ..

# Create local configuration files
echo -e "${BLUE}⚙️  Creating configuration files...${NC}"

# Create .env file for local development
cat > .env << EOF
# Local Development Configuration
FIREBASE_PROJECT_ID=your-project-id
GOOGLE_MAPS_API_KEY=your-maps-api-key
FIREBASE_WEB_API_KEY=your-web-api-key
EOF

# Create local Firebase configuration
if [ ! -f ".firebaserc" ]; then
    cat > .firebaserc << EOF
{
  "projects": {
    "default": "your-project-id"
  }
}
EOF
fi

echo -e "${GREEN}✅ Development environment setup complete!${NC}"
echo ""
echo -e "${YELLOW}📝 Next steps:${NC}"
echo "1. Update .env file with your actual API keys"
echo "2. Update .firebaserc with your Firebase project ID"
echo "3. Update app/google-services.json with your Firebase config"
echo "4. Run: firebase emulators:start (for local testing)"
echo "5. Run: ./deploy.sh (to deploy to Firebase)"
echo ""
echo -e "${BLUE}🔗 Useful commands:${NC}"
echo "• firebase emulators:start    - Start local emulators"
echo "• firebase deploy            - Deploy to production"
echo "• npm run test               - Run tests"
echo "• ./test_system.js           - Run system tests"
echo ""
echo -e "${GREEN}Happy coding! 🚀${NC}"