# Daniel's Repository of Random Things

This is a collection of several Java-based websites and some other things.

At some point I intend to split out the data library, the HTTP library and so forth into separate repos.


## Packaging multiweb

    mvn package -am -pl multiweb

## Blog deployment

EC2 checks GitHub's `master` every two minutes. The deployment service tests
and packages a fresh checkout using the server's Maven cache. New dependencies
must be cached for `daniel-deploy` first. The database stays outside both
releases. A failed startup or HTTP check switches back to the previous release.

    curl -sS -o /dev/null -w '%{redirect_url}\n' https://daniel.lubarov.com/_version
    ssh ec2 'sudo journalctl -u daniel-deploy -n 40 --no-pager'

The host uses installed copies of `script/deploy-blog` and `script/systemd/`.
Changes to those files require a separate install on EC2.

