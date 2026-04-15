class CustomWebpackPlugin {
  apply(compiler) {
    console.log("From CustomWebpackPlugin")
    console.log(process.argv);
  }
}

module.exports = CustomWebpackPlugin;
