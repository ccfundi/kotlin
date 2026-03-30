fun main(){
    var employeeObject=Employee()
    employeeObject.manage()
    employeeObject.task()

}

open class Manager{
    fun manage(){
        println("The manager is able to manage work")
    }

}


class Employee:Manager(){
    fun task(){
        println("The employee is able to do any task assigned by the manager")
    }

}