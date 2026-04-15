module.exports = function (source) {
	console.log("From loader")
	console.log(process.argv);
	return source;
};
