logger.quiet("in ${project.name} prop parent is ${project.parent?.name} and MYPROP is ${project.findProperty("MYPROP")}")
logger.quiet("also parent's MYPROP is ${project.parent?.findProperty("MYPROP")}")
