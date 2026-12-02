import { StyleSheet, View } from 'react-native'
import { Text } from 'react-native-paper'

type Props = {
  label: string
  amount: number
  bold?: boolean
}

const ResultRow = ({ label, amount, bold = false }: Props) => {
  const textStyle = [styles.text, bold && styles.bold]

  return (
    <View style={styles.row}>
      <Text style={textStyle}>{label}</Text>
      <Text style={textStyle}>${amount.toFixed(2)}</Text>
    </View>
  )
}

const styles = StyleSheet.create({
  row: {
    flexDirection: 'row',
    justifyContent: 'space-between',
  },
  text: {
    fontSize: 22,
  },
  bold: {
    fontWeight: 'bold',
  },
})

export default ResultRow
