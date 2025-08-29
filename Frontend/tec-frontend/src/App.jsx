import React, { useState, useEffect } from 'react';
import { User, MapPin, Menu, X } from 'lucide-react';
import ProfileScreen from './components/ProfileScreen';
import AttendanceScreen from './components/AttendanceScreen';
import Navigation from './components/Navigation';
import LoadingSpinner from './components/LoadingSpinner';

function App() {
  const [currentScreen, setCurrentScreen] = useState('profile');
  const [loading, setLoading] = useState(true);
  const [employee, setEmployee] = useState(null);
  const [menuOpen, setMenuOpen] = useState(false);

  // Mock employee ID - in real app this would come from authentication
  const employeeId = 1;

  useEffect(() => {
    // Simulate loading and fetch initial employee data
    const timer = setTimeout(() => {
      setLoading(false);
    }, 1500);

    return () => clearTimeout(timer);
  }, []);

  if (loading) {
    return <LoadingSpinner />;
  }

  return (
    <div className="min-h-screen bg-gradient-to-br from-slate-50 to-slate-100">
      {/* Header */}
      <header className="bg-white shadow-sm border-b border-slate-200 sticky top-0 z-50">
        <div className="px-4 py-3 flex items-center justify-between">
          <div className="flex items-center space-x-3">
            <div className="w-8 h-8 bg-gradient-to-r from-blue-600 to-blue-700 rounded-lg flex items-center justify-center">
              <User className="w-5 h-5 text-white" />
            </div>
            <div>
              <h1 className="text-lg font-semibold text-slate-900">Employee Portal</h1>
              <p className="text-xs text-slate-500">Welcome back!</p>
            </div>
          </div>
          <button
            onClick={() => setMenuOpen(!menuOpen)}
            className="p-2 rounded-lg hover:bg-slate-100 transition-colors"
          >
            {menuOpen ? <X className="w-5 h-5" /> : <Menu className="w-5 h-5" />}
          </button>
        </div>
      </header>

      {/* Side Menu Overlay */}
      {menuOpen && (
        <div 
          className="fixed inset-0 bg-black/50 z-40"
          onClick={() => setMenuOpen(false)}
        >
          <div className="absolute top-0 right-0 w-64 h-full bg-white shadow-xl">
            <div className="p-4 border-b border-slate-200">
              <h3 className="font-semibold text-slate-900">Menu</h3>
            </div>
            <div className="p-4 space-y-2">
              <button
                onClick={() => {
                  setCurrentScreen('profile');
                  setMenuOpen(false);
                }}
                className={`w-full text-left p-3 rounded-lg transition-colors ${
                  currentScreen === 'profile' 
                    ? 'bg-blue-50 text-blue-700' 
                    : 'hover:bg-slate-50'
                }`}
              >
                <User className="inline w-4 h-4 mr-2" />
                My Profile
              </button>
              <button
                onClick={() => {
                  setCurrentScreen('attendance');
                  setMenuOpen(false);
                }}
                className={`w-full text-left p-3 rounded-lg transition-colors ${
                  currentScreen === 'attendance' 
                    ? 'bg-blue-50 text-blue-700' 
                    : 'hover:bg-slate-50'
                }`}
              >
                <MapPin className="inline w-4 h-4 mr-2" />
                Attendance
              </button>
            </div>
          </div>
        </div>
      )}

      {/* Main Content */}
      <main className="pb-20">
        {currentScreen === 'profile' && (
          <ProfileScreen 
            employeeId={employeeId} 
            employee={employee}
            setEmployee={setEmployee}
          />
        )}
        {currentScreen === 'attendance' && (
          <AttendanceScreen employeeId={employeeId} />
        )}
      </main>

      {/* Bottom Navigation */}
      <Navigation 
        currentScreen={currentScreen}
        setCurrentScreen={setCurrentScreen}
      />
    </div>
  );
}

export default App;