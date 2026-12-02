import React, { useEffect, useState } from 'react';
import {
  ActivityIndicator,
  FlatList,
  Pressable,
  ScrollView,
  StyleSheet,
  Text,
  View,
} from 'react-native';
import { SafeAreaProvider, SafeAreaView } from 'react-native-safe-area-context';
import { StatusBar } from 'expo-status-bar';

const USERS_URL = 'https://jsonplaceholder.typicode.com/users';

function UserItem({ user, onPress }) {
  return (
    <Pressable
      style={({ pressed }) => [styles.userItem, pressed && styles.userItemPressed]}
      onPress={onPress}
    >
      <Text style={styles.userName}>{user.name}</Text>
      <Text style={styles.userEmail}>{user.email}</Text>
    </Pressable>
  );
}

function Detail({ label, value }) {
  return (
    <>
      <Text style={styles.detailLabel}>{label}</Text>
      <Text style={styles.detailValue}>{value}</Text>
    </>
  );
}

function UserDetails({ user, onBack }) {
  return (
    <ScrollView contentContainerStyle={styles.details}>
      <Pressable style={styles.backButton} onPress={onBack}>
        <Text style={styles.backButtonText}>Back to Users</Text>
      </Pressable>

      <Text style={styles.title}>User Details</Text>

      <Detail label="ID" value={user.id} />
      <Detail label="Name" value={user.name} />
      <Detail label="Username" value={user.username} />
      <Detail label="Email" value={user.email} />
      <Detail label="Phone" value={user.phone} />
      <Detail label="Website" value={user.website} />

      <Text style={styles.sectionTitle}>Address</Text>
      <Text style={styles.detailValue}>
        {user.address.street}, {user.address.suite}
      </Text>
      <Text style={styles.detailValue}>
        {user.address.city}, {user.address.zipcode}
      </Text>
      <Detail
        label="Coordinates"
        value={`Lat: ${user.address.geo.lat}  Lng: ${user.address.geo.lng}`}
      />

      <Text style={styles.sectionTitle}>Company</Text>
      <Detail label="Company Name" value={user.company.name} />
      <Detail label="Catch Phrase" value={user.company.catchPhrase} />
      <Detail label="Business" value={user.company.bs} />
    </ScrollView>
  );
}

function UsersScreen() {
  const [users, setUsers] = useState([]);
  const [selectedUser, setSelectedUser] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    const loadUsers = async () => {
      try {
        setLoading(true);
        setError(null);
        const response = await fetch(USERS_URL);
        if (!response.ok) {
          throw new Error(`HTTP error: ${response.status}`);
        }
        const data = await response.json();
        setUsers(data);
      } catch (err) {
        setError('Unable to load users.');
      } finally {
        setLoading(false);
      }
    };
    loadUsers();
  }, []);

  if (loading) {
    return (
      <View style={styles.centered}>
        <ActivityIndicator size="large" />
        <Text style={styles.message}>Loading users...</Text>
      </View>
    );
  }

  if (error) {
    return (
      <View style={styles.centered}>
        <Text style={styles.errorText}>{error}</Text>
      </View>
    );
  }

  if (selectedUser === null) {
    return (
      <SafeAreaView style={styles.container}>
        <Text style={styles.title}>Users</Text>
        <FlatList
          data={users}
          keyExtractor={(item) => item.id.toString()}
          renderItem={({ item }) => (
            <UserItem user={item} onPress={() => setSelectedUser(item)} />
          )}
        />
      </SafeAreaView>
    );
  }

  return (
    <SafeAreaView style={styles.container}>
      <UserDetails user={selectedUser} onBack={() => setSelectedUser(null)} />
    </SafeAreaView>
  );
}

export default function App() {
  return (
    <SafeAreaProvider>
      <StatusBar style="dark" />
      <UsersScreen />
    </SafeAreaProvider>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: '#F4F6F8',
    padding: 16,
  },
  centered: {
    flex: 1,
    justifyContent: 'center',
    alignItems: 'center',
    padding: 20,
  },
  title: {
    fontSize: 28,
    fontWeight: 'bold',
    marginBottom: 16,
  },
  userItem: {
    backgroundColor: 'white',
    padding: 16,
    marginBottom: 10,
    borderRadius: 10,
  },
  userItemPressed: {
    opacity: 0.6,
  },
  userName: {
    fontSize: 18,
    fontWeight: 'bold',
  },
  userEmail: {
    fontSize: 14,
    marginTop: 4,
  },
  message: {
    marginTop: 10,
    fontSize: 16,
  },
  errorText: {
    fontSize: 18,
    color: '#B00020',
  },
  details: {
    paddingBottom: 30,
  },
  backButton: {
    alignSelf: 'flex-start',
    backgroundColor: '#1D4ED8',
    paddingVertical: 10,
    paddingHorizontal: 14,
    borderRadius: 8,
    marginBottom: 18,
  },
  backButtonText: {
    color: 'white',
    fontWeight: 'bold',
  },
  sectionTitle: {
    fontSize: 20,
    fontWeight: 'bold',
    marginTop: 20,
    marginBottom: 8,
  },
  detailLabel: {
    fontSize: 13,
    fontWeight: 'bold',
    marginTop: 10,
  },
  detailValue: {
    fontSize: 16,
    marginTop: 2,
  },
});
