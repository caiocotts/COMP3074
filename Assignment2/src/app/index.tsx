import { ResultRow } from '@/components'
import { useState } from 'react'
import { StyleSheet, ToastAndroid, View } from 'react-native'
import { Button, Divider, TextInput } from 'react-native-paper'
import { SafeAreaView } from 'react-native-safe-area-context'

type PayResult = {
  pay: number
  overtimePay: number
  totalPay: number
  tax: number
}

const emptyResult: PayResult = {
  pay: 0,
  overtimePay: 0,
  totalPay: 0,
  tax: 0,
}

const Index = () => {
  const [hoursWorked, setHoursWorked] = useState('')
  const [hourlyRate, setHourlyRate] = useState('')
  const [taxRate, setTaxRate] = useState('')
  const [result, setResult] = useState<PayResult>(emptyResult)

  const handleCalculate = () => {
    const [hw, hr, tr] = [hoursWorked, hourlyRate, taxRate].map((v) => (v === '' ? NaN : Number(v)))

    if ([hw, hr, tr].filter((v) => Number.isNaN(v) || v < 0).length > 0) {
      ToastAndroid.show('Please fill out all fields with valid numbers', ToastAndroid.SHORT)
      return
    }
    const [overtimeHours, normalizedHours] = hw > 40 ? [hw - 40, hw - (hw - 40)] : [0, hw]

    const pay = normalizedHours * hr
    const overtimePay = overtimeHours > 0 ? overtimeHours * hr * 1.5 : 0.0
    const totalPay = pay + overtimePay
    const tax = pay * (tr / 100)

    setResult({
      pay: pay,
      overtimePay: overtimePay,
      totalPay: totalPay,
      tax: tax,
    })
  }

  return (
    <SafeAreaView style={styles.container} edges={['bottom', 'left', 'right']}>
      <View style={styles.form}>
        <TextInput
          placeholder="Hours Worked"
          inputMode="decimal"
          value={hoursWorked}
          onChangeText={setHoursWorked}
        />
        <TextInput
          placeholder="Hourly Rate"
          inputMode="decimal"
          value={hourlyRate}
          onChangeText={setHourlyRate}
        />
        <TextInput
          placeholder="Tax Rate (%)"
          inputMode="decimal"
          value={taxRate}
          onChangeText={setTaxRate}
        />
        <Button mode="contained" onPress={handleCalculate}>
          Calculate Pay
        </Button>
      </View>

      <View style={styles.results}>
        <ResultRow label="Pay:" amount={result.pay} />
        <ResultRow label="Overtime Pay:" amount={result.overtimePay} />
        <Divider />
        <ResultRow label="Total Pay:" amount={result.totalPay} bold />
        <ResultRow label="Tax:" amount={result.tax} />
      </View>
    </SafeAreaView>
  )
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    padding: 16,
    justifyContent: 'space-between',
  },
  form: {
    gap: 12,
  },
  results: {
    gap: 8,
  },
})

export default Index
