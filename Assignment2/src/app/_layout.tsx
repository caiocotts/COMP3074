import { Drawer } from 'expo-router/drawer'
import { PaperProvider } from 'react-native-paper'

export default function RootLayout() {
  return (
    <PaperProvider>
      <Drawer>
        <Drawer.Screen name="index" options={{ drawerLabel: 'Main', title: 'Assignment 2' }} />
        <Drawer.Screen name="about" options={{ drawerLabel: 'About', title: 'Assignment 2' }} />
      </Drawer>
    </PaperProvider>
  )
}
