// A Promise that resolves with a value
const myPromise = new Promise((resolve) => {
  resolve(10);
});

// Using .then() to handle the resolved value
myPromise
  .then((number) => {
    // This function runs with the resolved value (10)
    console.log(number); // Output: 10
    return number * 3; // Returns a new value for the next .then()
  })
  .then((doubledNumber) => {
    // This function runs with the returned value (20)
    console.log(doubledNumber); // Output: 20
  })
  .catch((error) => {
    // This would run if any of the above Promises failed
    console.error('An error occurred:', error);
  });