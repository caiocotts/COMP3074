import { StyleSheet, View } from 'react-native'
import { Text } from 'react-native-paper'

const About = () => {
  return (
    <View style={styles.container}>
      <Text variant="titleLarge">Caio dos Santos Cotts Quintão</Text>
      <Text variant="titleMedium">Student ID: 101571045</Text>
    </View>
  )
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'center',
    gap: 8,
  },
})

export default About
