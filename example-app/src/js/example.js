import { SmsVerification } from 'capacitor-sms-verification';

window.testEcho = () => {
    const inputValue = document.getElementById("echoInput").value;
    SmsVerification.echo({ value: inputValue })
}
