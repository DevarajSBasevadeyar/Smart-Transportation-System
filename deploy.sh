#!/bin/bash

# Smart College Transportation System Deployment Script

echo "🚌 Smart College Transportation System Deployment"
echo "================================================="

# Check if Firebase CLI is installed
if ! command -v firebase &> /dev/null; then
    echo "❌ Firebase CLI is not installed. Please install it first:"
    echo "npm install -g firebase-tools"
    exit 1
fi

# Check if user is logged in to Firebase
if ! firebase projects:list &> /dev/null; then
    echo "❌ Please login to Firebase first:"
    echo "firebase login"
    exit 1
fi

echo "📋 Checking project setup..."

# Check if firebase.json exists
if [ ! -f "firebase.json" ]; then
    echo "⚠️  firebase.json not found. Initializing Firebase project..."
    firebase init
fi

echo "🔧 Building Cloud Functions..."
cd functions
npm install
npm run build
cd ..

echo "🚀 Deploying to Firebase..."

# Deploy Firestore rules and indexes
echo "📄 Deploying Firestore rules and indexes..."
firebase deploy --only firestore:rules,firestore:indexes

# Deploy Cloud Functions
echo "⚡ Deploying Cloud Functions..."
firebase deploy --only functions

# Deploy Realtime Database rules (if they exist)
if [ -f "database.rules.json" ]; then
    echo "🔒 Deploying Realtime Database rules..."
    firebase deploy --only database
fi

echo "✅ Deployment completed successfully!"
echo ""
echo "📱 Next steps:"
echo "1. Update your google-services.json file with your Firebase project configuration"
echo "2. Add your Google Maps API key to AndroidManifest.xml"
echo "3. Import sample data using Firebase Console or Admin SDK"
echo "4. Build and run the Android app"
echo ""
echo "🔗 Useful links:"
echo "- Firebase Console: https://console.firebase.google.com"
echo "- Google Cloud Console: https://console.cloud.google.com"
echo ""
echo "Happy tracking! 🚌📍"