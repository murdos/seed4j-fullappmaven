module.exports = {
  '*.{md,json*,yml,html,css,scss,java,xml,feature}': ['prettier --write'],
  '*.proto': () => ['mvn proto-backwards-compatibility:backwards-compatibility-check', 'git add *proto.lock'],
};
