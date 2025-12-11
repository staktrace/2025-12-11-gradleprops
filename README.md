Run `gradle help`

Actual output:
```
...
> Configure project :
in simple-fixture prop MYPROP is root-group

> Configure project :lib1
in lib1 prop MYPROP is group-one

> Configure project :lib1:api
in api prop parent is lib1 and MYPROP is root-group
also parent's MYPROP is group-one
...
```

Why is MYPROP "root-group" for `:lib1:api`??? The parent project (`:lib1`) has a MYPROP of `group-one` as expected, and the recursive findProperty search from `:lib1:api` should hit that first.
