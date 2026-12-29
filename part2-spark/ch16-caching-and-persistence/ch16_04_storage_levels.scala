import org.apache.spark.storage.StorageLevel

val diskOrders = ordersDF.persist(StorageLevel.DISK_ONLY)
diskOrders.count()

println(diskOrders.storageLevel == StorageLevel.DISK_ONLY)

diskOrders.unpersist()
