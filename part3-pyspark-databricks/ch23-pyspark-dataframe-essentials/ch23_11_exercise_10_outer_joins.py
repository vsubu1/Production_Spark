for how in ["inner", "left", "right", "full"]:
    rows = employees.join(departments, on="dept_id", how=how).count()
    print(f"{how:>5} join: {rows} rows")
