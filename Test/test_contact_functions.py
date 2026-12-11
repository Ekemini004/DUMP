#import unittest

from unittest import TestCase

#class TestContactApp(unittest.TestCase):

#import contact_app_functions

from contact_app_functions import create_contact, clear_contact


class TestContactApp(TestCase):
#
#
#    def test_sample(self):
#
#        self.assertEqual(90,90)
#
#        self.assertTrue(True)
#
#        self.assertFalse(False)



    def test_that_new_number_can_be_created_and_saved(self):

        clear_contact()

        first_name = "daniel"

        last_name = "messiah"

        phone_number = "09076445"

        contact = create_contact(first_name, last_name, phone_number)


        self.assertEqual(type(contact), list)

        self.assertEqual(len(contact), 3)

        self.assertEqual("09076445", contact[-1])


 
    def test_that_duplicate_contacts_can_not_be_created(self):

        clear_contact()
      
        first_name = "james"

        last_name = "matthew"

        phone_number = "09076445"

        create_contact(first_name, last_name, phone_number)

        
        first_name = "Tolola"

        last_name = "okon"

        phone_number = "09076445"        

        contact = create_contact(first_name, last_name, phone_number)

 
        #find, and count are some cool functions for working with lists

        self.assertIsNone(contact)

        #self.assertIsNOne(contact)



#your test cases dont run line by line; 
        
        
